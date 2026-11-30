import type {Microcycle, Technique, TrainingDay, TrainingUnit} from "../PlanClasses.ts";
import {makeDayView} from "./day.ts";
import {findThingInTable, makeListWithSwap} from "../Util.ts";

export class MicroView {

    private readonly rootTable:HTMLTableElement = document.createElement("table");

    private readonly microcycle: Microcycle;

    getMicroView() {return this.rootTable};

    constructor(micro: Microcycle) {
        this.microcycle = micro;
        this.buildTableFromTrainingUnits(micro.trainingUnits);
        /* shows the name of the micro. is disabled because for now the user cant look at multiple microcycles but only the first of each meso.
        but because the name of the micro is "micro 1", which suggests that there are more, which there are not, showing the name would be unintuitive for the user.
        */
        // const caption = document.createElement("caption");
        // caption.textContent = micro.name;
        // this.rootTable.caption = caption;
        this.rootTable.style.minWidth = "690px";    //so that edit and delete buttons dont get stacked ontop of ea/o.
        this.rootTable.style.overflow = "auto";
    }

    buildTableFromTrainingUnits(trainingUnits: TrainingUnit[]) {

        this.rootTable.classList.add("parent-table");

        this.rootTable.tHead = document.createElement("thead");

        trainingUnits.forEach(unit => this.addUnitHeader(unit));

        const tbody = document.createElement("tbody");

        // wie viele rows werden gebraucht (ist von unit zu unit unterschiedlich -> max länge nehmen)
        const rowCount = Math.max(...trainingUnits.map(unit => unit.trainingDays.length));

        /**
         * Wraps a day view in a Td and adds some buttons.
         * @param day Day
         * @param unit Unit containing day
         */
        const addDayViewCell = (day: TrainingDay, unit:TrainingUnit): HTMLTableCellElement => {
            const dayview: HTMLTableElement = makeDayView(day)
            const parentTd = document.createElement("td");
            parentTd.classList.add("put-content-top");
            const btRow = document.createElement("tr");
            const delBt = document.createElement("button");
            const editBt = document.createElement("button");
            const doneBt = document.createElement("button");
            doneBt.textContent = "Done";
            doneBt.hidden = true;
            editBt.textContent = "🖊";
            delBt.textContent = "🗑️";
            btRow.classList.add("put-content-right");
            btRow.replaceChildren(editBt, delBt, doneBt);
            parentTd.replaceChildren(btRow, dayview);
            editBt.addEventListener("click", () => {
                editBt.hidden = true;
                delBt.hidden = true;
                doneBt.hidden = false;
                const nameInput = document.createElement("input");
                nameInput.addEventListener("input", () => {
                    doneBt.disabled = nameInput.value.trim() === "";
                    unit.trainingDays.forEach((day2)=> {if (day!==day2 && day2.name === nameInput.value) doneBt.disabled = true})
                });
                nameInput.defaultValue = dayview.caption!.textContent;

                dayview.caption?.replaceChildren(nameInput);
                const doneAction = () => {
                    editBt.hidden = false;
                    delBt.hidden = false;
                    doneBt.hidden = true;
                    const caption = document.createElement("caption");
                    const newname = nameInput.value.trim();
                    caption.textContent = newname;
                    dayview.caption = caption;
                    day.name = newname;
                    doneBt.removeEventListener("click", doneAction);
                }
                doneBt.addEventListener("click", doneAction);
            });

            delBt.addEventListener("click", () => {
                if (!window.confirm("Are you sure you want to delete " + day.name + " of " + unit.name + "?")) return;
                let rowi = 0;
                let coli = 0;
                for (let i = 0; i < tbody.rows.length; i++) {
                    const row = tbody.rows[i];
                    for (let j = 0; j < row.cells.length; j++) {
                        if (row.cells[j] === parentTd) {
                            rowi = i;
                            coli = j;
                            break;
                        }
                    }
                }
                parentTd.replaceChildren();
                if (unit.trainingDays.indexOf(day) !== -1) unit.trainingDays.splice(unit.trainingDays.indexOf(day),1);  //remove day from unit

                while (tbody.rows[rowi + 1].cells[coli].draggable) {
                    MicroView.swapTDs(parentTd, tbody.rows[rowi+1].cells[coli], coli, tbody.rows[rowi], tbody.rows[rowi+1]);
                    rowi++;
                }
                let allempty = true;
                for (let cell of tbody.rows[rowi].cells) {
                    if (cell.children.length !== 0) allempty = false;
                }
                if (allempty) {
                    //remove empty row
                    tbody.removeChild(tbody.rows[rowi]);
                }
            });

            return parentTd;
        }

        const dragAllowedCells = new Set<HTMLTableCellElement>(); //cells allowed for drag-drop

        for (let rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            const row = document.createElement("tr");

            for (let colIndex = 0; colIndex < trainingUnits.length; colIndex++) {
                if (trainingUnits[colIndex].trainingDays[rowIndex] != null) {
                    const parentTd = addDayViewCell(trainingUnits[colIndex].trainingDays[rowIndex], trainingUnits[colIndex]);
                    row.appendChild(parentTd);
                    parentTd.draggable = true;
                    dragAllowedCells.add(parentTd);
                } else row.appendChild(document.createElement("td"));   //importantly not draggable. no empty cells can be dragged around (meaning empty cells (among others that arent days) can be identified by draggable=false).
            }

            tbody.appendChild(row);
        }

        const enableCellDrag = new EnableCellDragInTable(tbody, dragAllowedCells);
        enableCellDrag.setAfterDrag((coli: number, index_rowd: number, index_rowt: number) => {
            const unit = trainingUnits[coli];
            console.log(unit.trainingDays.map((unit) => unit.name));
            const dayd = unit.trainingDays[index_rowd];
            unit.trainingDays[index_rowd] = unit.trainingDays[index_rowt];
            unit.trainingDays[index_rowt] = dayd;
            console.log(unit.trainingDays.map((unit) => unit.name));

            // const sorteddays = []
            // for (let i = 0; i < (index_rowd < index_rowt ? index_rowd : index_rowt); i++) {
            //     sorteddays.push(unit.trainingDays[i]);
            // }
            // sorteddays.push((index_rowd < index_rowt ? unit.trainingDays[index_rowt] : unit.trainingDays[index_rowd]));
            //
            // for (let i = (index_rowd < index_rowt ? index_rowd : index_rowt) +1; i < (index_rowd < index_rowt ? index_rowt : index_rowd); i++) {
            //     sorteddays.push(unit.trainingDays[i]);
            // }
            // sorteddays.push((index_rowd < index_rowt ? unit.trainingDays[index_rowd] : unit.trainingDays[index_rowt]));
            //
            // for (let i = (index_rowd < index_rowt ? index_rowt : index_rowd) +1; i < unit.trainingDays.length; i++) {
            //     sorteddays.push(unit.trainingDays[i]);
            // }
            //
            // unit.trainingDays = sorteddays;

            console.log(unit.trainingDays.map((unit) => unit.name));
        });

        const addBtRow = document.createElement("tr");
        tbody.appendChild(addBtRow);

        const addBtRowIndex = () => {
            for (let i = 0; i < tbody.rows.length; i++) {
                if (tbody.rows[i] === addBtRow) return  i;
            }
            return -1;
        }

        const makeAddDayBt = () => {

            const addDayBt = document.createElement("button");
            addDayBt.textContent = "Add Day";
            const addbtCell = document.createElement("td");
            addbtCell.appendChild(addDayBt);
            addBtRow.appendChild(addbtCell);

            const colIndex = () => {
                const n = findThingInTable(tbody, addDayBt);
                if (n !== undefined) return n.coli;
                throw new Error("Add day button has vanished")
            }

            const enableDisableAddDayBts = (disabled: boolean) => {
                for (let cell of addBtRow.cells) {
                    for (let child of cell.children) {
                        if (child instanceof HTMLButtonElement && child.textContent === addDayBt.textContent) child.disabled = disabled;
                    }
                }
            }
            addDayBt.addEventListener("click", () => {
                enableDisableAddDayBts(true);

                const day = new class implements TrainingDay {
                    work: Technique[] = [];
                    name: String = "";
                }
                //first make create-day-ui
                const nameInput = document.createElement("input");
                const addBt = document.createElement("button");
                const cancelBt = document.createElement("button");

                addBt.textContent = "Add";
                addBt.disabled = true;
                cancelBt.textContent = "Cancel";

                cancelBt.addEventListener("click", () => {
                    tbody.rows[freeCellIndex].cells[colIndex()].replaceChildren();
                    enableDisableAddDayBts(false);
                });

                nameInput.addEventListener("input", () => {
                    if (nameInput.value.trim() !== "") addBt.disabled = false;
                    trainingUnits[colIndex()].trainingDays.forEach((day2) => {if (day!==day2 && day2.name === nameInput.value.trim()) addBt.disabled = true;})
                });

                addBt.addEventListener("click", () => {
                    day.name = nameInput.value.trim();
                    const newdaycell = addDayViewCell(day, trainingUnits[colIndex()]);
                    const newcells = makeListWithSwap(tbody.rows[freeCellIndex].cells, newdaycell, colIndex());
                    tbody.rows[freeCellIndex].replaceChildren();
                    newcells.forEach((cell) => tbody.rows[freeCellIndex].appendChild(cell));

                    trainingUnits[colIndex()].trainingDays.push(day);
                    enableDisableAddDayBts(false);

                    tbody.rows[freeCellIndex].cells[colIndex()].draggable = true
                    dragAllowedCells.add(tbody.rows[freeCellIndex].cells[colIndex()])
                    enableCellDrag.updateAllowed(dragAllowedCells);
                });

                let freeCellIndex = -1;
                // look if there's a free cell
                if (addBtRowIndex() > 0 && tbody.rows[addBtRowIndex()-1].cells[colIndex()].children.length === 0) {
                    freeCellIndex = addBtRowIndex()-1;
                    while (freeCellIndex > 0 && tbody.rows[freeCellIndex-1].cells[colIndex()].children.length === 0) {
                        freeCellIndex--;
                    }
                }

                if (freeCellIndex === -1) { //if not create one
                    const newrow = document.createElement("tr");
                    for (let i = 0; i < trainingUnits.length; i++) {
                        newrow.appendChild(document.createElement("td"));
                    }
                    cancelBt.addEventListener("click", () => tbody.removeChild(newrow));
                    addBtRow.before(newrow);
                    freeCellIndex = addBtRowIndex()-1;
                }
                // fill existing cell
                tbody.rows[freeCellIndex].cells[colIndex()].replaceChildren(nameInput, addBt, cancelBt);

            });
        }

        for (let colIndex = 0; colIndex < trainingUnits.length; colIndex++) {
            makeAddDayBt();
        }

        //add AddUnit bt
        const addUnitTd = document.createElement("td");
        const addUnitBt = document.createElement("button");
        addUnitBt.textContent = "↓  Add Unit";
        addUnitBt.style.width = "80px";
        addUnitBt.style.height = "25px";
        addUnitTd.appendChild(addUnitBt);
        addUnitTd.style.width = "80px"
        addUnitTd.style.border = "transparent";
        this.rootTable.tHead.appendChild(addUnitTd);

        addUnitBt.addEventListener("click", ()=> {
            /** Comes up with an available name for a new training unit. */
            const makeNewUnitName = () => {
                let i = 0;
                let name = "New Unit";
                while (trainingUnits.map((unit2) => unit2.name).includes(name)) {
                    i++;
                    name = i < 2 ? name + " 2" : "New Unit " + (i+1);
                }
                return name;
            }
            const newunit: TrainingUnit = {name: makeNewUnitName(), trainingDays: []};
            trainingUnits.push(newunit)
            this.rootTable.tHead?.removeChild(addUnitTd);
            this.addUnitHeader(newunit);
            this.rootTable.tHead?.appendChild(addUnitTd);
            for (let row of this.rootTable.rows) {
                if (row === addBtRow) continue;
                row.appendChild(document.createElement("td"));
            }
            console.log(trainingUnits.length + " + " + this.microcycle.trainingUnits.length)
            makeAddDayBt();
        });

        this.rootTable.appendChild(tbody);
    }

    addUnitHeader(unit: TrainingUnit) {

        const th = document.createElement("th");

        const editBt = document.createElement("button");
        const delBt = document.createElement("button");
        editBt.textContent = "🖊";
        delBt.textContent = "🗑️";
        const nameinput = document.createElement("input");
        const acceptBt = document.createElement("button");

        editBt.addEventListener("click", () => {
            th.replaceChildren(nameinput, acceptBt);

            nameinput.defaultValue = unit.name;
            nameinput.addEventListener("input", ()=> {
                const name = nameinput.value.trim();
                acceptBt.disabled = (name === "" || name === "New Unit");
                this.microcycle.trainingUnits.forEach((unit2) => {if (unit2 !== unit && unit2.name === name) acceptBt.disabled = true;})
            });

            acceptBt.textContent = "Done";
            acceptBt.addEventListener("click", () => {
                unit.name = nameinput.value.trim();
                th.textContent = nameinput.value.trim() + " ";
                th.append(editBt, delBt);
            });
        });

        delBt.addEventListener("click", ()=> {
            if (!window.confirm("Are you sure you want to delete " + unit.name + "?")) return;
            const index = this.microcycle.trainingUnits.indexOf(unit);
            if (index !== -1) {
                //first remove the column / cells from rows / i.e. the days
                for (let row of this.rootTable.rows) {
                    if (index > row.cells.length) continue;
                    row.removeChild(row.cells[index]);
                }
                //then remove the header
                this.rootTable.tHead?.removeChild(this.rootTable.tHead.children[index]);

                //then remove the data
                this.microcycle.trainingUnits.splice(index, 1);

                //remove empty rows
                const rowsToRemove= []
                for (let row of this.rootTable.rows) {
                    let empty = true;
                    for (let cell of row.cells) {
                        if (cell.children.length !== 0) {
                            empty = false;
                        }
                        console.log(cell)
                        console.log(empty)
                    }
                    if (empty) rowsToRemove.push(row);
                }
                rowsToRemove.forEach(row => row.remove());
            }
        });
        th.textContent = unit.name + " ";
        th.append(editBt, delBt);
        this.rootTable.tHead?.appendChild(th);
    }

    static swapTDs(dragged: HTMLTableCellElement, target: HTMLTableCellElement, index: number, rowd: HTMLTableRowElement, rowt:HTMLTableRowElement){

        const newrowd: HTMLTableCellElement[] = [];
        const newrowt: HTMLTableCellElement[] = [];

        for (let i = 0; i < index; i++) {
            newrowd.push(rowd.cells[i]);
            newrowt.push(rowt.cells[i]);
        }
        newrowd.push(target);
        newrowt.push(dragged);

        for (let i = index+1; i < rowd.cells.length; i++) {
            newrowd.push(rowd.cells[i]);
        }
        for (let i = index+1; i < rowt.cells.length; i++) {
            newrowt.push(rowt.cells[i]);
        }
        rowd.replaceChildren();
        rowt.replaceChildren();
        for (let htmlTableCellElement of newrowd) {
            rowd.appendChild(htmlTableCellElement);
        }
        for (let htmlTableCellElement of newrowt) {
            rowt.appendChild(htmlTableCellElement);
        }
    }

}


class EnableCellDragInTable {
    private table: HTMLTableSectionElement;
    private allowedCells: Set<HTMLTableCellElement> = new Set<HTMLTableCellElement>();

    private cellToColi: Map<HTMLTableCellElement, number> = new Map<HTMLTableCellElement, number>();
    private cellToRowi: Map<HTMLTableCellElement, number> = new Map<HTMLTableCellElement, number>();
    private cellToRow: Map<HTMLTableCellElement, HTMLTableRowElement> = new Map<HTMLTableCellElement, HTMLTableRowElement>();

    /**
     *
     * @param v function accepting a number (column index of dragged cell)
     */
    setAfterDrag(v: (coli:number, index_rowd: number, index_rowt: number) => void) {
        this.afterDrag = v;
    }

    private afterDrag = (coli: number, index_rowd: number, index_rowt: number) => {}

    updateAllowed(allowedCells: Set<HTMLTableCellElement>) {
        this.allowedCells = allowedCells;
        this.updateMaps();
    }

    private updateMaps = () => {
        for (let rowi = 0; rowi < this.table.rows.length; rowi++) {
            const row = this.table.rows[rowi];
            for (let i = 0; i < row.cells.length; i++) {
                this.cellToColi.set(row.cells[i], i);
                this.cellToRowi.set(row.cells[i], rowi);
                this.cellToRow.set(row.cells[i], row);
            }
        }
    };

    constructor(table: HTMLTableSectionElement, allowedCells: Set<HTMLTableCellElement>) {
        this.table = table;
        this.updateAllowed(allowedCells);
        this.updateMaps();
        this.enableCellDragInTable(table);
    }

    private enableCellDragInTable(table: HTMLTableSectionElement) {
        let draggedItem: HTMLTableCellElement | null = null;

        this.updateMaps();

        table.addEventListener("dragstart", (event) => {
            const target = event.target as HTMLElement;
            draggedItem = target.closest("td");
        });

        table.addEventListener("dragend", () => {
            draggedItem = null;
        });

        table.addEventListener("dragover", (event) => {
            event.preventDefault();

            if (!draggedItem) {
                return;
            }

            const target = (event.target as HTMLElement).closest("td");

            if (!target || target === draggedItem || !this.allowedCells.has(draggedItem) || !this.allowedCells.has(target) || this.cellToColi.get(target) !== this.cellToColi.get(draggedItem)) {
                return;
            }

            console.log("drag " + draggedItem.textContent + " onto " + target.textContent);

            const rect = target.getBoundingClientRect();
            const middle = rect.top + rect.height / 2;

            const index = this.cellToColi.get(draggedItem)!;
            const rowd = this.cellToRow.get(draggedItem)!;
            const rowt = this.cellToRow.get(target)!;

            const index_rowd = this.cellToRowi.get(draggedItem)!;
            const index_rowt = this.cellToRowi.get(target)!;

            if (event.clientY < middle) {
                if (this.cellToRowi.get(draggedItem)! < this.cellToRowi.get(target)!) return;
                MicroView.swapTDs(draggedItem, target, index, rowd, rowt);
            } else {
                if (this.cellToRowi.get(draggedItem)! > this.cellToRowi.get(target)!) return;
                MicroView.swapTDs(draggedItem, target, index, rowd, rowt);
            }
            this.updateMaps();
            this.afterDrag(index, index_rowd, index_rowt);
        });
    }
}
import type {APIFormat} from "../APICommunication.ts";
import {
    type Exercise,
    type MayoSet,
    type Progress,
    ProgressUnit,
    type SetList,
    type StraightSet,
    type SuperSet,
    type Technique,
    type TrainingDay,
    type WorkingSet
} from "../PlanClasses.ts";
import {copyProps} from "../Util.ts";

export function makeDayView(day: TrainingDay):HTMLTableElement {
    const table: HTMLTableElement = document.createElement("table");
    table.style.width = "100%";

    const thead = document.createElement("thead");
    for (const x of ["", "Exercise", "Sets", "Progress", ""]) {
        const namecell = document.createElement("th");
        namecell.textContent = x;
        thead.appendChild(namecell);
    }
    table.tHead = thead;

    const caption = document.createElement("caption");
    caption.textContent = day.name + "";
    table.caption = caption;

    const enableDragInTable = new EnableDragInTable(table);
    enableDragInTable.setAfterDrag((index_d, index_t) => {
        if (index_d > day.work.length || index_t > day.work.length) return;
        const technique_d = day.work[index_d];
        day.work[index_d] = day.work[index_t];
        day.work[index_t] = technique_d;
        console.log(day.work);
    })

    for (const technique of day.work) {
        const row = techToRow(day, technique, table, enableDragInTable);
        table.appendChild(row);
    }

    const addExButton  = document.createElement("button");
    addExButton.textContent = "➕💪";
    addExButton.addEventListener("click", async () => {
        let technique: Technique = {name : "", description : ""};
        const stuff = await techToEditableRow(technique)

        const row = stuff!.row;
        const accept = stuff!.accept;
        const cancel =  stuff!.cancel;

        const abort = () => {table.removeChild(row);} //TODO: display possible error message

        cancel.addEventListener("click", () => {abort()});
        accept.addEventListener("click", () => {
            cancel.dispatchEvent(new Event("click"));
            addExButton.before(techToRow(day, technique, table, enableDragInTable));
            enableDragInTable.update();
            day.work.push(technique);
        });

        addExButton.before(row);
        enableDragInTable.update();
    });

    table.appendChild(addExButton);
    enableDragInTable.update();
    return table;
}


async function techToEditableRow(technique: Technique) {
    const addExRow = document.createElement("tr");

    let newTechnique: Technique | null = null;

    let fromExisting = true;

    const cancelButton = document.createElement("button");
    cancelButton.textContent = "Cancel";
    const acceptButton = document.createElement("button");
    acceptButton.textContent = "Add";
    acceptButton.addEventListener("click", () => {
        copyProps(newTechnique, technique)
    });
    acceptButton.disabled = true;

    const selectTechniqueDropdown = makeSelectTechniqueDropdown();

    const selectProgressDropdown = makeSelectProgressDropdown();

    const techCell = document.createElement("td");
    const exCell = document.createElement("td");
    const setCell = document.createElement("td");
    const progCell = document.createElement("td");
    const buttonCell = document.createElement("td");

    techCell.textContent = "☰  ";
    techCell.draggable = true;
    techCell.appendChild(selectTechniqueDropdown);

    exCell.style.textAlign = "center";
    setCell.style.textAlign = "center";
    buttonCell.style.textAlign = "center";
    progCell.style.textAlign = "center";

    buttonCell.appendChild(acceptButton);
    buttonCell.appendChild(cancelButton);

    selectTechniqueDropdown.addEventListener("change", async () => {
        exCell.replaceChildren();
        setCell.replaceChildren();
        progCell.replaceChildren();

        if (selectTechniqueDropdown.options[selectTechniqueDropdown.selectedIndex].textContent === "Straight set") {
            let straightset: StraightSet = {description: "", exercise: {name:"", secondaryTargets: [], primaryTargets: []}, name: "", rest: 0, workingSets: []}
            if (!fromExisting) {
                const techResponse = await fetch("/api/technique/Straightset");
                const techAPIFormat = await techResponse.json() as APIFormat;

                if (techResponse.status != 200) {
                    if (fromExisting) acceptButton.dispatchEvent(new Event("click"));
                    else cancelButton.dispatchEvent(new Event("click")); //todo: err message
                    return;
                }

                straightset = techAPIFormat.data as StraightSet;
            } else copyProps(technique, straightset);

            newTechnique = straightset;

            const chooseExDropdownStuff = await makeChooseExerciseDropdown();
            const chooseExDropdown = chooseExDropdownStuff.selectExercises;
            exCell.replaceChildren(chooseExDropdown);   // always replace children of these cells
            acceptButton.disabled = false;
            chooseExDropdown.addEventListener("change", () => {
                straightset.exercise = (chooseExDropdownStuff.exercises)[chooseExDropdown.selectedIndex];
            });

            let progress: Progress = new class implements Progress {increment = 1;progressUnit = ProgressUnit.KILOS;};

            selectProgressDropdown.addEventListener("change", () => {
                let progressUnit: ProgressUnit = ProgressUnit.REPS;
                if (selectProgressDropdown.options[selectProgressDropdown.selectedIndex].textContent === "kilos") progressUnit = ProgressUnit.KILOS;
                else if (selectProgressDropdown.options[selectProgressDropdown.selectedIndex].textContent === "seconds") progressUnit = ProgressUnit.SECONDS;
                progress.progressUnit = progressUnit;
                straightset.workingSets.forEach((workingset) => workingset.progress = progress);
            });

            const addWorkingset = async (add: boolean) => {
                if (add) {
                    const newsetResponse = await  fetch("/api/technique/Workingset");
                    const newset: WorkingSet = (await newsetResponse.json() as APIFormat).data as WorkingSet;
                    newset.progress = progress;
                    straightset.workingSets.push(newset);
                } else {
                    if (straightset.workingSets.length !== 1) straightset.workingSets.pop();
                }
                setCell.replaceChildren(straightset.workingSets.length + "  ", addSetButton, rmSetButton);
            };

            const addSetButton = document.createElement("button");
            const rmSetButton = document.createElement("button");
            addSetButton.textContent = "+";
            rmSetButton.textContent = "-";
            addSetButton.addEventListener("click", () => addWorkingset(true));
            rmSetButton.addEventListener("click", () => addWorkingset(false));

            if (fromExisting) {
                for (let i = 0; i < chooseExDropdown.options.length; i++) {
                    if (chooseExDropdown.options[i].textContent === (technique as StraightSet).exercise.name) {
                        chooseExDropdown.selectedIndex = i;
                        break;
                    }
                }
                let progUnit = progressUnitToString((technique as StraightSet).workingSets[0].progress).toUpperCase();
                if (!progUnit.endsWith("s")) progUnit += "S";
                if (progUnit === "KILOS") selectProgressDropdown.selectedIndex = 0;
                if (progUnit === "REPS") selectProgressDropdown.selectedIndex = 1;
                if (progUnit === "SECONDS") selectProgressDropdown.selectedIndex = 2;

                setCell.replaceChildren(straightset.workingSets.length + "  ", addSetButton, rmSetButton);
            } else {
                chooseExDropdown.dispatchEvent(new Event("change"));
                addSetButton.dispatchEvent(new Event("click"));  //initialize
            }

            progCell.replaceChildren(selectProgressDropdown);
            selectProgressDropdown.dispatchEvent(new Event("change"));
            acceptButton.disabled = false;

        } else if (selectTechniqueDropdown.options[selectTechniqueDropdown.selectedIndex].textContent === "Rep match") {
            let mayoset: MayoSet = {description: "", exercise: {name: "", primaryTargets: [], secondaryTargets: []}, initialRest: 0, multiplier: 0, name: "", rest: 0, workingSet: {progress: {increment: 1, progressUnit: ProgressUnit.REPS}, reps: 0, weight: 0}};
            if (!fromExisting) {
                const response = await fetch("/api/technique/Mayoset");
                const format = await response.json() as APIFormat;
                if (response.status != 200) {
                   cancelButton.dispatchEvent(new Event("click"));
                   return;
                }
                mayoset = format.data as MayoSet;
            } else copyProps(technique, mayoset);

            newTechnique = mayoset;
            setCell.replaceChildren("Rep match");

            const chooseExDropdownStuff = await makeChooseExerciseDropdown();
            const chooseExDropdown = chooseExDropdownStuff.selectExercises;
            exCell.replaceChildren(chooseExDropdown);   // always replace children of these cells
            chooseExDropdown.addEventListener("change", () => {
                mayoset.exercise = (chooseExDropdownStuff.exercises)[chooseExDropdown.selectedIndex];
            });

            if (fromExisting) {
                for (let i = 0; i < chooseExDropdown.options.length; i++) {
                    if (chooseExDropdown.options[i].textContent === (technique as MayoSet).exercise.name) {
                        chooseExDropdown.selectedIndex = i;
                        break;
                    }
                }
                let progUnit = progressUnitToString((technique as MayoSet).workingSet.progress).toUpperCase();
                if (!progUnit.endsWith("s")) progUnit += "S";
                if (progUnit === "KILOS") selectProgressDropdown.selectedIndex = 0;
                if (progUnit === "REPS") selectProgressDropdown.selectedIndex = 1;
                if (progUnit === "SECONDS") selectProgressDropdown.selectedIndex = 2;
            }

            chooseExDropdown.dispatchEvent(new Event("change"));

            selectProgressDropdown.addEventListener("change", () => {
                let progress: ProgressUnit = ProgressUnit.REPS;
                if (selectProgressDropdown.options[selectProgressDropdown.selectedIndex].textContent === "kilos") progress = ProgressUnit.KILOS;
                else if (selectProgressDropdown.options[selectProgressDropdown.selectedIndex].textContent === "seconds") progress = ProgressUnit.SECONDS;

                mayoset.workingSet.progress = new class implements Progress {increment = 1;progressUnit = progress;};
            });
            progCell.replaceChildren(selectProgressDropdown);
            selectProgressDropdown.dispatchEvent(new Event("change"));
            acceptButton.disabled = false;

        } else if (selectTechniqueDropdown.options[selectTechniqueDropdown.selectedIndex].textContent === "Super set") {
            let superset: SuperSet = {description: "", exercises: [], name: "", setMatrix: []};

            if (!fromExisting) {
                const response = await fetch("/api/technique/Superset");
                const format = await response.json() as APIFormat;
                if (response.status != 200) {
                    if (fromExisting) acceptButton.dispatchEvent(new Event("click"));
                    else cancelButton.dispatchEvent(new Event("click"));
                    return;
                }
                superset = format.data as SuperSet;
            } else copyProps(technique, superset);

            newTechnique = superset;

            const exesTable = document.createElement("table");
            const addExRow = document.createElement("tr");
            exesTable.replaceChildren(addExRow);
            exCell.replaceChildren(exesTable);

            const progTable = document.createElement("table");
            progCell.replaceChildren(progTable);

            const plusExButton = document.createElement("button");
            plusExButton.textContent = "+";
            addExRow.replaceChildren(plusExButton);

            interface ExAndSets {
                exercise: Exercise;
                sets: SetList;
            }

            async function addExercise (exAndSets: ExAndSets | null) {
                const newExRow = document.createElement("tr");
                newExRow.style.textAlign = "center";

                const getIndex = () => {
                    let index = 0;
                    for (let i = 0; i < exesTable.rows.length; i++) if (exesTable.rows[i] === newExRow) index=i;    //get index of removed row
                    return index;
                }

                const selectProgressDropdown = makeSelectProgressDropdown();
                const progressRow = document.createElement("tr");
                progressRow.replaceChildren(selectProgressDropdown);
                progTable.children.length != 0 ? progTable.lastChild?.after(progressRow) : progTable.replaceChildren(progressRow);

                const chooseExDropdownStuff= await makeChooseExerciseDropdown();
                const chooseExDropdown = chooseExDropdownStuff.selectExercises;
                newExRow.appendChild(chooseExDropdown);
                chooseExDropdown.addEventListener("change", () => {
                    superset.exercises[getIndex()] = (chooseExDropdownStuff.exercises[chooseExDropdown.selectedIndex]);    // change the exercise
                });

                if (exAndSets == null) {
                    superset.exercises.push(chooseExDropdownStuff.exercises[chooseExDropdown.selectedIndex]);  // add the new exercise.

                    let progress: Progress = new class implements Progress {increment = 1;progressUnit = ProgressUnit.KILOS;};
                    const setList: SetList = {workingSets2: []};

                    for (let i = 0; i < (superset.setMatrix.length != 0 ? superset.setMatrix[0].workingSets2.length : 1); i++) {
                        const newsetResponse = await  fetch("/api/technique/Workingset");
                        const newset: WorkingSet = (await newsetResponse.json() as APIFormat).data as WorkingSet;
                        newset.progress = progress;
                        setList.workingSets2.push(newset);
                    }
                    superset.setMatrix.push(setList);

                } else {
                    for (let i = 0; i < chooseExDropdown.options.length; i++) {
                        if (chooseExDropdown.options[i].textContent === exAndSets.exercise.name) {
                            chooseExDropdown.selectedIndex = i;
                            break;
                        }
                    }
                    let progUnit = progressUnitToString(exAndSets.sets.workingSets2[0].progress).toUpperCase();
                    if (!progUnit.endsWith("s")) progUnit += "S";
                    if (progUnit === "KILOS") selectProgressDropdown.selectedIndex = 0;
                    if (progUnit === "REPS") selectProgressDropdown.selectedIndex = 1;
                    if (progUnit === "SECONDS") selectProgressDropdown.selectedIndex = 2;
                }

                setCell.replaceChildren(superset.setMatrix[0].workingSets2.length + "  ", addSetButton, rmSetButton);

                const removeExButton = document.createElement("button");
                removeExButton.textContent = "🗑️";
                removeExButton.addEventListener("click", () => {
                    if (superset.exercises.length === 1) return;    //cant remove the only exercise
                    const index = getIndex();

                    exesTable.removeChild(newExRow);
                    progTable.removeChild(progressRow);

                    const newExesList = [];   //next, remove the removed exercise from the superset. since i cant remove by index, make a new list excluding the removed exericse
                    const newSetMatrix = [];
                    for (let i = 0; i < index; i++) {
                        newExesList.push(superset.exercises[i]);
                        newSetMatrix.push(superset.setMatrix[i]);
                    }
                    for (let i = index+1; i < superset.exercises.length; i++) {
                        newExesList.push(superset.exercises[i]);
                        newSetMatrix.push(superset.setMatrix[i]);
                    }
                    superset.exercises = newExesList;   //put new list in place
                    superset.setMatrix = newSetMatrix;

                });
                newExRow.appendChild(removeExButton);

                selectProgressDropdown.addEventListener("change", () => {
                    let progressUnit: ProgressUnit = ProgressUnit.REPS;
                    if (selectProgressDropdown.options[selectProgressDropdown.selectedIndex].textContent === "kilos") progressUnit = ProgressUnit.KILOS;
                    else if (selectProgressDropdown.options[selectProgressDropdown.selectedIndex].textContent === "seconds") progressUnit = ProgressUnit.SECONDS;

                    let index = 0;
                    for (let i = 0; i < progTable.rows.length; i++) {
                        if (progTable.rows[i] === progressRow) {
                            index = i;
                            break;
                        }
                    }

                    superset.setMatrix[index].workingSets2.forEach((workingset) => workingset.progress.progressUnit = progressUnit);
                });

                exesTable.lastChild?.before(newExRow);
            }

            plusExButton.addEventListener("click", async () => addExercise(null));

            const addSetButton = document.createElement("button");
            const rmSetButton = document.createElement("button");
            addSetButton.textContent = "+";
            rmSetButton.textContent = "-";

            addSetButton.addEventListener("click", async () => {

                for (const setList of superset.setMatrix) {
                    const newsetResponse = await  fetch("/api/technique/Workingset");
                    const newset: WorkingSet = (await newsetResponse.json() as APIFormat).data as WorkingSet;

                    newset.progress = new class implements Progress {increment = 1;progressUnit = ProgressUnit.KILOS;};

                    newset.progress.progressUnit = setList.workingSets2[0].progress.progressUnit;
                    newset.progress.increment = setList.workingSets2[0].progress.increment;
                    setList.workingSets2.push(newset);
                }
                setCell.replaceChildren(superset.setMatrix[0].workingSets2.length + "  ", addSetButton, rmSetButton);
            });

            rmSetButton.addEventListener("click", () => {
                if (superset.setMatrix[0].workingSets2.length === 1) return;
                superset.setMatrix.forEach((setList) => {
                    setList.workingSets2.pop();
                });
                setCell.replaceChildren(superset.setMatrix[0].workingSets2.length + "  ", addSetButton, rmSetButton);
            });

            if (!fromExisting) plusExButton.dispatchEvent(new Event("click"));
            else {
                for (let i = 0; i < superset.exercises.length; i++) {
                    await addExercise(new class implements ExAndSets {
                        exercise = superset.exercises[i];
                        sets = superset.setMatrix[i];
                    });
                }
            }
            acceptButton.disabled = false;
        }
    });

    if (technique.name === "Straight set") {
        selectTechniqueDropdown.selectedIndex = 0
    } else if (technique.name === "Mayo set") {
        selectTechniqueDropdown.selectedIndex = 1
    } else if (technique.name === "Super set") {
        selectTechniqueDropdown.selectedIndex = 2
    } else {
        selectTechniqueDropdown.selectedIndex = -1;
        fromExisting = false;
    }
    if (fromExisting) {
        selectTechniqueDropdown.dispatchEvent(new Event("change"));
        selectTechniqueDropdown.disabled = true;
    }

    addExRow.appendChild(techCell);
    addExRow.appendChild(exCell);
    addExRow.appendChild(setCell);
    addExRow.appendChild(progCell);
    addExRow.appendChild(buttonCell);

    return {"row" : addExRow, "accept" : acceptButton, "cancel" : cancelButton};
}

function makeSelectTechniqueDropdown() {
    const selectTechnique: HTMLSelectElement = document.createElement("select");
    const straightOption = document.createElement("option");
    const mayoOption = document.createElement("option");
    const superOption = document.createElement("option");
    straightOption.textContent = "Straight set";
    mayoOption.textContent = "Rep match";
    superOption.textContent = "Super set";
    selectTechnique.options.add(straightOption);
    selectTechnique.options.add(mayoOption);
    selectTechnique.options.add(superOption);
    return selectTechnique;
}

function makeSelectProgressDropdown() {
    const selectProgress: HTMLSelectElement = document.createElement("select");
    const kiloOption = document.createElement("option");
    const repOption = document.createElement("option");
    const secOption = document.createElement("option");
    kiloOption.textContent = "kilos";
    repOption.textContent = "reps";
    secOption.textContent = "seconds";
    selectProgress.options.add(kiloOption);
    selectProgress.options.add(repOption);
    selectProgress.options.add(secOption);
    return selectProgress;
}

/**
 * @return select : HTMLSelectElement, list : Exercise[]
 */
async function makeChooseExerciseDropdown() {

    const selectExercises: HTMLSelectElement = document.createElement("select");
    const exercises:Exercise[] = []

    for (const extype of ["Push", "Pull", "Corrective", "Abs", "Legs"]) {
        const group = document.createElement("optgroup")
        group.label = extype;
        const exResponse = await fetch("/api/exercises/" + extype.toLowerCase());
        const exAPIFormat = await exResponse.json() as APIFormat;
        if (exResponse.status !== 200) continue;
        for (const exercise of exAPIFormat.data as Exercise[]) {
            const option = document.createElement("option");
            option.textContent = exercise.name;
            group.append(option);
            exercises.push(exercise);
        }
        selectExercises.append(group)
    }

    return {selectExercises, exercises};
}

/**
 * Take a technique and return a table row representing it.
 */
function techToRow (day: TrainingDay, technique: Technique, table: HTMLTableElement, enableDragInTable: EnableDragInTable)  {

    const row = document.createElement("tr");

    const dragCell: HTMLTableCellElement = document.createElement("td");
    dragCell.textContent = "☰";
    dragCell.draggable = true;

    const nameCell = document.createElement("td");
    const setsCell = document.createElement("td");
    const progCell = document.createElement("td");
    const buttonCell = document.createElement("td");
    nameCell.style.textWrap = "balance"
    setsCell.style.textAlign = "center";
    buttonCell.style.textAlign = "center";
    buttonCell.style.verticalAlign = "middle"

    const editButton = document.createElement("button");
    const delButton = document.createElement("button");

    editButton.addEventListener("click", async () => {
        let row_index = -1;
        for (let i = 0; i < table.rows.length; i++) {
            if (table.rows[i] === row) {
                row_index = i;
                break;
            }
        }
        const editRowContents = await techToEditableRow(technique);
        if (!editRowContents) {return}

        if (row_index !== -1) table.rows[row_index].before(editRowContents.row);
        else table.lastChild?.before(editRowContents!.row);

        table.removeChild(row);

        enableDragInTable.update();
        editRowContents!.accept.textContent = "Done";
        editRowContents?.accept.addEventListener("click", () => {
            if (row_index !== -1) table.rows[row_index]!.before(techToRow(day, technique, table, enableDragInTable));    //must do recursive so techToRow must handle button func internally
            else table.lastChild!.before(techToRow(day, technique, table, enableDragInTable));
            table.removeChild(editRowContents?.row);
            enableDragInTable.update();
        });
        editRowContents.row.lastChild!.removeChild(editRowContents?.cancel);
    });
    delButton.addEventListener("click", () => {
        const index = day.work.indexOf(technique);
        if (!window.confirm("Are you sure you want to delete " + nameCell.textContent + " in " + day.name + "?")) return;
        if (index !== -1) {
            day.work.splice(index, 1);
        }
        table.removeChild(row);
    });

    editButton.textContent = "✏️";
    delButton.textContent = "🗑️";

    buttonCell.appendChild(editButton);
    buttonCell.appendChild(delButton);

    row.appendChild(dragCell);
    row.appendChild(nameCell);
    row.appendChild(setsCell);
    row.appendChild(progCell);
    row.appendChild(buttonCell);

    if (technique.name === "Mayo set") {

        const mayoset = technique as MayoSet;
        nameCell.textContent = mayoset.exercise.name;
        setsCell.textContent = "Rep match";
        progCell.textContent = "+" + mayoset.workingSet.progress.increment + " " + progressUnitToString(mayoset.workingSet.progress);

    } else if (technique.name === "Straight set") {

        const straightset = technique as StraightSet;
        nameCell.textContent = straightset.exercise.name
        setsCell.textContent = straightset.workingSets.length + "";
        progCell.textContent = straightset.workingSets.length != 0 ? "+" + straightset.workingSets[0].progress.increment + " " + progressUnitToString(straightset.workingSets[0].progress) : "";

    } else if (technique.name === "Super set") {

        const superSet = technique as SuperSet;
        const exerciseList = document.createElement("ol");
        exerciseList.classList.add("superset-list");

        superSet.exercises.forEach((exercise) => {
            const exLi = document.createElement("li");
            exLi.textContent = exercise.name;
            exerciseList.appendChild(exLi);
        });
        nameCell.replaceChildren(exerciseList);

        setsCell.textContent = superSet.setMatrix[0].workingSets2.length + " each";

        const progressList = document.createElement("ol");
        progressList.classList.add("superset-list");
        for (let i = 0; i < superSet.setMatrix.length; i++) {
            const progLi = document.createElement("li");
            // the progress of the first set of each exercise is displayed
            progLi.textContent = "+" + superSet.setMatrix[i].workingSets2[0].progress.increment + " " + progressUnitToString(superSet.setMatrix[i].workingSets2[0].progress);
            progressList.appendChild(progLi);
        }
        progCell.replaceChildren(progressList);


    } else {
        nameCell.textContent = "Error parsing " + technique.name;
    }

    return row;
}

/**
 * @return the ProgressUnit of the Progress as string.
 * @param progress
 */
function progressUnitToString(progress: Progress): String {
    if (Number.isInteger(progress.progressUnit)) {
        if (progress.progressUnit === 0) return "kg";
        if (progress.progressUnit === 1) return (progress.increment === 1 ? "rep" : "reps");
        return (progress.increment === 1 ? "second" : "seconds");
    } else {
        const progUnit:string = (progress.progressUnit as unknown as string);
        if (progUnit === "KILOS") return "kg";
        if (progUnit === "REPS") return (progress.increment === 1 ? "rep" : "reps");
        if (progUnit === "SECONDS") return (progress.increment === 1 ? "second" : "seconds");
    }
    return (progress.progressUnit as unknown as string);
}

class EnableDragInTable {

    private table: HTMLTableElement;

    private allowedChildren: HTMLTableRowElement[] = [];

    update() {
        this.allowedChildren = [];
        for (let child of this.table.rows) this.allowedChildren.push(child);  //the item may only be dragged to those rows
    }

    /**
     *
     * @param v function accepting a number (column index of dragged cell)
     */
    setAfterDrag(v: (index_d: number, index_t: number) => void) {
        this.afterDrag = v;
    }

    // @ts-ignore
    private afterDrag = (index_d: number, index_t: number) => {}

    constructor(table: HTMLTableElement) {
        this.table = table;
        this.update();
        this.enableDragInTable(table);
    }

    /**
     * Enables drag-and-drop reordering of rows inside the table. <br>
     * Does NOT make the rows draggable, that needs to be done before.
     * @param table A table
     */
    private enableDragInTable(table: HTMLTableElement) {

        let draggedItem: HTMLTableRowElement | null = null;

        table.addEventListener("dragstart", (event) => {
            const target = event.target as HTMLElement;
            draggedItem = target.closest("tr");
        });

        table.addEventListener("dragend", () => {
            draggedItem = null;
        });

        table.addEventListener("dragover", (event) => {
            event.preventDefault();

            if (!draggedItem) {
                return;
            }

            const target = (event.target as HTMLElement).closest("tr");

            if (!target || target === draggedItem || this.allowedChildren.indexOf(target) === -1 || this.allowedChildren.indexOf(draggedItem) === -1) {
                return;
            }

            const rect = target.getBoundingClientRect();
            const middle = rect.top + rect.height / 2;

            let index_d = -1, index_t = -1;
            for (let i = 0; i < table.rows.length; i++) {//def assigns both variables bcuz rn allowedchildren = table.rows. HOWEVER, there might be rows representing unadded exercises
                if (table.rows[i] === draggedItem) index_d = i;
                else if (table.rows[i] === target) index_t = i;
            }

            if (event.clientY < middle) {
                target.before(draggedItem);
                if (index_d > index_t) this.afterDrag(index_d, index_t);    //only call if there's been a swap
            } else {
                target.after(draggedItem);
                if (index_d < index_t) this.afterDrag(index_d, index_t)
            }
        });
    }
}


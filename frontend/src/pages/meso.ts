import type {Mesocycle} from "../PlanClasses.ts";
import {MicroView} from "./micro.ts";
import {isValidName} from "../Util.ts";

export function makeMesoView(mesocycle: Mesocycle):HTMLDivElement {
    const root = document.createElement("div");
    const namerow = document.createElement("tr");
    namerow.classList.add("centered");
    namerow.textContent = mesocycle.name;
    const editNameBt = document.createElement("button");
    editNameBt.textContent = "✏️";
    const doneNameBt = document.createElement("button");
    const nameinput = document.createElement("input");
    doneNameBt.textContent = "Done";
    namerow.append(editNameBt);

    editNameBt.addEventListener("click", () => {
        namerow.replaceChildren(nameinput, doneNameBt);
        nameinput.defaultValue = mesocycle.name;
        nameinput.addEventListener("input", () => {
            doneNameBt.disabled = nameinput.value === "" || !isValidName(nameinput.value);
        });
    });
    doneNameBt.addEventListener("click", () => {
        mesocycle.name = nameinput.value;
        namerow.replaceChildren(mesocycle.name, editNameBt);
    });

    const descRow = document.createElement("tr");
    descRow.classList.add("centered");
    descRow.textContent = "Description:"
    const editDescBt = document.createElement("button");
    const doneDescBt = document.createElement("button");
    editDescBt.textContent = "✏️";
    doneDescBt.hidden = true;
    doneDescBt.textContent = "Done";
    descRow.append(editDescBt, doneDescBt);

    const descRow2 = document.createElement("tr");
    const descText = document.createElement("p");
    descText.textContent = mesocycle.description !== null && mesocycle.description !== "" ? mesocycle.description : "";
    descRow2.classList.add("centered");

    const descArea = document.createElement("textarea");
    descArea.hidden = true;
    descRow2.append(descText, descArea);

    editDescBt.addEventListener("click", () => {
        descArea.value = descText.textContent;
        descArea.hidden = false;
        descText.hidden = true;
        editDescBt.hidden = true;
        doneDescBt.hidden = false;
    });
    doneDescBt.addEventListener("click", () => {
        mesocycle.description = descArea.value;
        doneDescBt.hidden = true;
        editDescBt.hidden = false;
        descArea.hidden = true;
        descText.hidden = false;
        descText.textContent = mesocycle.description;
    });

    root.append(namerow,descRow,descRow2,new MicroView(mesocycle.microcycles[0]).getMicroView());

    return root;
}
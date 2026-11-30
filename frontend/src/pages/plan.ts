import type {Mesocycle} from "../PlanClasses.ts";
import {makeMesoView} from "./meso.ts";

export function makePlanView(mesocycle: Mesocycle) {
    const root = document.createElement("div");
    const backBt = document.createElement("button");
    const saveBt = document.createElement("button");
    backBt.textContent = "< Back";
    saveBt.textContent = "💾 Save";
    root.style.paddingLeft = "15px";
    root.style.paddingRight = "10px";
    root.style.paddingTop = "5px";
    saveBt.style.margin = "3px"

    root.append(backBt, saveBt, makeMesoView(mesocycle));

    saveBt.addEventListener("click", async () => {
        const response = await fetch(`/api/savemeso/`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(mesocycle)
        });

        if (!response.ok) {
            throw new Error(`HTTP error: ${response.status}`);
        }
    });

    return root;
}
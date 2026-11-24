import './style.css'

import type {APIFormat} from "./APICommunication.ts";
import type {Exercise, Mesocycle, Microcycle, TrainingUnit} from "./PlanClasses.ts";
import {makeMesoView} from "./pages/meso.ts";
import {showDayView} from "./pages/day.tsx";
import {MicroView} from "./pages/micro.ts";
import {makePlanView} from "./pages/plan.ts";
// import heroImg from './assets/hero.png'
// import typescriptLogo from './assets/typescript.svg'
// import viteLogo from './assets/vite.svg'
// import { setupCounter } from './counter.ts'

//
// import type {APIFormat} from "../APICommunication.ts";
// import type {Exercise, Mesocycle} from "../PlanClasses.ts";


const path = window.location.pathname;
let elements = path.split("/");
if (elements[0] === "") {
    elements = elements.slice(1, elements.length);
}

/*
elements[x] -> ..
0 -> "plans"
1 -> meso ID
2 -> micro number
3 -> unit number
4 -> day number
 */
if (elements.length > 0 && elements[0] === "plans") {
    if (elements.length == 1) {
        //TODO: plans overview
    } else {
        const apiResponsePromise = await fetch("/api" + window.location.pathname);
        const apiResponse = await (apiResponsePromise).json() as APIFormat;

        if (elements.length === 2) {
            document.getElementById("indexRoot")!.replaceChildren(makePlanView(apiResponse.data as Mesocycle));
        } else if (elements.length === 3) {
            const microview = new MicroView(apiResponse.data as Microcycle);
            document.getElementById("indexRoot")!.replaceChildren(microview.getMicroView());
        } else if (elements.length === 4) {
            // unit overview
            // document.getElementById("indexRoot")!.appendChild(makeUnitView(apiResponse.data as TrainingUnit));
        } else if (elements.length === 5) {
            // TODO: day overview
            showDayView(apiResponse);
        } else {
            //TODO: erroneous URL
        }
    }


}


(document.getElementById("heading")! as HTMLHeadingElement).textContent = elements.join(",")


const fetchMesoButton = document.getElementById("fetchMesoButton")! as HTMLButtonElement;
const mesoIDInput = document.getElementById("mesoIDInput")! as HTMLInputElement;
const jsonField = document.getElementById("jsonArea")! as HTMLTextAreaElement;

fetchMesoButton.addEventListener("click", async () => {
    const mesoResponse = await fetch(mesoIDInput.value);
    try {
        const result = await mesoResponse.json() as APIFormat;
        if (result.state == 0) {
            if (result.dataType == "Exercise") jsonField.value = (result.data as Exercise).primaryTargets[0].name;
            else if (result.dataType == "Mesocycle") jsonField.value = (result.data as Mesocycle).name
        } else jsonField.value = result.state + " | " + result.dataType + " | " + result.errMsgUser;
    } catch (e) {
        jsonField.value = await mesoResponse.text()
    }

});
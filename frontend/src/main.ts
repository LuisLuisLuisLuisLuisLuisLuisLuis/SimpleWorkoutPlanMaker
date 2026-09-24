import './style.css'
import {Exercise, type Mesocycle} from "./PlanClasses.ts";
import type {APIFormat} from "./APICommunication.ts";

// import heroImg from './assets/hero.png'
// import typescriptLogo from './assets/typescript.svg'
// import viteLogo from './assets/vite.svg'
// import { setupCounter } from './counter.ts'

const helloResponse = await fetch("/api/hello");
const message = await helloResponse.text();

// const planResponse = await fetch("/api/current");
// const currentPlan = await planResponse.json();

document.querySelector<HTMLDivElement>('#dif')!.innerHTML = `
<h1>${message}</h1>`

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
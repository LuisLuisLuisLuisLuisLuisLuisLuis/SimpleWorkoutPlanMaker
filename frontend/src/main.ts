import './style.css'
import type {APIFormat} from "./APICommunication.ts";
import type {Mesocycle, PlanList} from "./PlanClasses.ts";
import {makeMesoView} from "./pages/meso.ts";

window.addEventListener("error", (event: ErrorEvent) => {
    console.error(event.error);
    window.alert("An unexpected error occurred: " + event.message)
});

window.addEventListener("unhandledrejection", (event: PromiseRejectionEvent) => {
    console.error("Unhandled promise rejection:", event.reason);
    const message = event.reason instanceof Error ? event.reason.message : String(event.reason);
    window.alert("Unhandled promise rejection: " + message)
});

const path = window.location.pathname;
let elements = path.endsWith("/") ? path.slice(0, path.length-1).split("/") : path.split("/");
console.log(path)
console.log(path.slice(0, path.length-1))
if (elements.length > 1) {
    elements = elements.slice(1, elements.length);  //-> for example [plans, 1]
} else elements = []
console.log("e="+elements.length + elements)

/*
elements[x] -> ..
0 -> "plans"
1 -> meso ID
2 -> micro number
3 -> unit number
4 -> day number
 */


function makeBackBt() {
    const backBt = document.createElement("button");
    backBt.textContent = "↩️ Back";
    return backBt;
}

function makeRoot() {
    const root = document.createElement("div");
    root.style.paddingLeft = "15px";
    root.style.paddingRight = "10px";
    root.style.paddingTop = "5px";
    return root;
}

function makePlanView(mesocycle: Mesocycle) {

    const backBt = makeBackBt()
    const saveBt = document.createElement("button");
    saveBt.textContent = "💾 Save";
    saveBt.style.margin = "3px"

    const root = makeRoot();
    root.append(backBt, saveBt, makeMesoView(mesocycle));

    saveBt.addEventListener("click", async () => {
        const response = await fetch(`/api/savemeso`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(mesocycle)
        });

        if (!response.ok) {
            const api = (await response.json()) as APIFormat;
            window.alert(api.errMsgUser);
            console.log(api.errMsgDev);
        }
    });

    backBt.addEventListener("click", () => window.location.pathname = "/plans");

    document.getElementById("indexRoot")!.replaceChildren(root);
}

async function makePlansList() {
    const root = makeRoot();
    const caption = document.createElement("caption");
    caption.textContent = "Your Plans:";
    caption.style.textWrap = "nowrap";
    caption.style.marginTop = "20px";
    const apiResponsePromise = await fetch("/api/listplans");
    const apiResponse = await (apiResponsePromise).json() as APIFormat;
    if (apiResponsePromise.status !== 200) {
        doError("An unexpected error occurred:" + apiResponse.errMsgUser, apiResponse.errMsgDev);
        return;
    }
    const listroot = document.createElement("ul");
    root.append(caption, listroot);
    const newplanBt = document.createElement("button");
    newplanBt.style.marginBottom = "6px"
    newplanBt.textContent = "📝 New Plan";
    newplanBt.addEventListener("click" ,() => {
        window.location.pathname = "/plans/new";
    });
    listroot.append(newplanBt);
    for (let nameAndId of apiResponse.data as PlanList[]) {
        const mesoLi = document.createElement("li");
        const viewBt = document.createElement("button");
        const delBt = document.createElement("button");
        viewBt.textContent = "🗓️ View";
        delBt.textContent = "🗑️ Delete";

        viewBt.addEventListener("click", async () =>  {
            const promise = await fetch("/api/plans/" + nameAndId.id);
            const api = await (promise).json() as APIFormat;
            if (promise.status !== 200) {
                doError("An unexpected error occurred: " + api.errMsgUser, api.errMsgDev);
                return;
            } else window.location.pathname += (window.location.pathname.endsWith("/") ? nameAndId.id : "/" + nameAndId.id);
        });
        delBt.addEventListener("click", async () => {
            if (window.confirm("Are you sure you want to delete " + nameAndId.name + "(id=" + nameAndId.id + ")?")) {
                await fetch("/api/del_plan_id/" + nameAndId.id);
                listroot.removeChild(mesoLi);
            }
        });
        mesoLi.append(nameAndId.name + " ", viewBt, delBt);
        listroot.append(mesoLi);
    }

    document.getElementById("indexRoot")!.replaceChildren(root);
}

function doError(errMsgUser:string, errMsgDev:string) {
    window.alert(errMsgUser);
    console.log("errMsgUser:" + errMsgUser + ", errMsgDev:" + errMsgDev)
}

if (elements.length > 0) {
    if (elements.length == 1) {
        if (elements[0] === "plans") {
            makePlansList();
        } else {
            //bad url
            doError("This page does not exist", window.location.pathname);
            window.location.pathname = "/plans"
        }

    } else if (elements[0] === "plans") {
        if (elements[1] === "new") {
            const newMeso:Mesocycle = {description: "a new plan", microcycles: [{
                    name: "Microcycle 1",
                    description: "",
                    trainingUnits: []
                }], name: "New Plan"}
            makePlanView(newMeso);
        } else {
            const apiResponsePromise = await fetch("/api/plans/" + elements[1]);    //only meso view possible
            const apiResponse = await (apiResponsePromise).json() as APIFormat;
            console.log(apiResponse)
            if (apiResponsePromise.status !== 200) {
                doError(apiResponse.errMsgUser, apiResponse.errMsgDev);
                window.location.pathname = "/plans"
            }
            else {
                makePlanView(apiResponse.data as Mesocycle);
            }
        }

    } else {
        //bad url. try accessing one of /plans, /exercises
        doError("This page does not exist", window.location.pathname);
        window.location.pathname = "/plans"
    }
} else {
    window.location.pathname = "/plans"
}
import content from "./HTML/tableTest.html?raw"

export function tableTest() {
    (document.getElementById("contentRoot")!).innerHTML = content;
}
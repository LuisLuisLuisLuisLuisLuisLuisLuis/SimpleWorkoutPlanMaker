
const root = document.getElementById("rootDiv");
root!.style.display = "flex";
root!.style.justifyContent = "center";

const homebt = document.createElement("button");
homebt.textContent = "Home";
homebt.addEventListener("click", () => {
    window.location.pathname = "/plans";
});

const params = new URLSearchParams(window.location.search);
if (params.get("reason") !== null) {
    root!.append(params.get("reason")!);
} else root!.append("This page does not exist");

root!.append(homebt);
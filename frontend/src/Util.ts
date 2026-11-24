export function makeListWithSwap(array: HTMLCollection, obj: HTMLTableCellElement, index: number) {
    const newlist = []
    for (let i = 0; i < index; i++) {
        newlist.push(array[i]);
    }
    newlist.push(obj);
    for (let i = index+1; i < array.length; i++) {
        newlist.push(array[i]);
    }
    return newlist;
}
export function copyProps(old: any, nw: any) {
    for (const key in old) nw[key] = old[key]
}
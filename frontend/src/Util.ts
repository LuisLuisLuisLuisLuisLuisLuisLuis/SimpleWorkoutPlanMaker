export function isValidName(input: string): boolean {
    return /^[a-zA-Z0-9_-]+( [a-zA-Z0-9_-]+)*$/.test(input);
}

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

export function findThingInTable(table: HTMLTableElement | HTMLTableSectionElement, ting: HTMLElement) {
    for (let k = 0; k < table.rows.length; k++) {
        const row = table.rows[k];
        for (let l = 0; l < row.cells.length; l++) {
            const cell = row.cells[l];
            for (let child of cell.children) {
                if (ting === child) return {"rowi":k,"coli":l}
            }
        }
    }
    return undefined
}
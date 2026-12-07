function f9272(arg0) {
  let arr;
  let tmp;
  [tmp, arr] = arg0;
  if (typeof arr === "string") {
    const items = [, ];
    items[0] = tmp;
    items[1] = closure_1_7.safeDecodeURIComponent(arr);
    return items;
  } else {
    const _Array = Array;
    const items1 = [, ];
    items1[0] = tmp;
    if (Array.isArray(arr)) {
      items1[1] = arr.map(() => { /* body not rendered: F10758 */ });
      return items1;
    } else {
      items1[1] = arr;
      return items1;
    }
  }
}

function f9278(arg0) {
  let arr;
  let tmp;
  [tmp, arr] = arg0;
  if (closure_1_0.has(tmp)) {
    return [];
  } else {
    const _Array = Array;
    if (Array.isArray(arr)) {
      const found = arr.filter(closure_2_12);
      return found.map(function() { /* body not rendered: F10759 */ });
    } else {
      const tmp4 = arr == null || typeof arr !== "object";
      if (tmp4) {
        const items = [, ];
        items[0] = tmp;
        const _String = String;
        items[1] = String(arr);
        const items1 = [];
        items1[0] = items;
        return items1;
      } else {
        return [];
      }
    }
  }
}

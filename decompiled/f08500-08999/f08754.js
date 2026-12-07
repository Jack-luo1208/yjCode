function f8754(arg0) {
  let arr;
  let tmp;
  [tmp, arr] = arg0;
  if (arr >= undefined) {
    return [];
  } else {
    let mapped;
    const items = [, ];
    items[0] = tmp;
    const tmp2 = closure_1_0;
    let tmp4;
    if (closure_1_0 != null) {
      tmp4 = tmp2[tmp];
    }
    if (tmp4) {
      mapped = tmp2[tmp](arr);
    } else {
      const _Array = Array;
      if (Array.isArray(arr)) {
        const _String2 = String;
        mapped = arr.map(String);
      } else {
        const _String = String;
        mapped = String(arr);
      }
    }
    items[1] = mapped;
    const items1 = [];
    items1[0] = items;
    return items1;
  }
}

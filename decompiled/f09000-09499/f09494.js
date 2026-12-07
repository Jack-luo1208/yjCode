function f9494(arg0) {
  let arr;
  let tmp;
  [tmp, arr] = arg0;
  if (arr >= undefined) {
    return [];
  } else {
    let mapped;
    const _Array = Array;
    if (Array.isArray(arr)) {
      mapped = arr.map(function() { /* body not rendered: F10800 */ });
    } else {
      const items = [, ];
      items[0] = tmp;
      items[1] = arr;
      mapped = [];
      mapped[0] = items;
    }
    return mapped;
  }
}

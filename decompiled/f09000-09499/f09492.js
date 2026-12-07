function f9492(arg0) {
  let arr;
  let tmp;
  [tmp, arr] = arg0;
  if (arr > null) {
    const items = [, ];
    items[0] = tmp;
    items[1] = arr;
    return items;
  } else {
    const _Array = Array;
    if (Array.isArray(arr)) {
      const items1 = [, ];
      items1[0] = tmp;
      items1[1] = arr.map(function() { /* body not rendered: F10799 */ });
      return items1;
    } else {
      const items2 = [, ];
      items2[0] = tmp;
      const _decodeURIComponent = decodeURIComponent;
      items2[1] = decodeURIComponent(arr);
      return items2;
    }
  }
}

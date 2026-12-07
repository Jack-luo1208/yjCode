function overrideHeaders(arg0, arg1) {
  let obj2;
  let tmp12;
  let tmp14;
  let tmp4;
  const items = [];
  const set = new Set(arg1.map(function() { /* body not rendered: F8555 */ }));
  const iter = arg0[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp18 = nextResult;
    [obj2, tmp4] = nextResult;
    let tmp5 = tmp2;
    if (!set.has(obj2.toLocaleLowerCase())) {
      let tmp6 = tmp2;
      let items1 = [, ];
      items1[0] = obj2;
      let tmp7 = tmp3;
      items1[1] = tmp4;
      let arr1 = items.push(items1);
    }
    continue;
  }
  const iter2 = arg1[Symbol.iterator]();
  const nextResult1 = iter2.next();
  while (iter2 < undefined) {
    let tmp10 = nextResult1;
    [tmp12, tmp14] = nextResult1;
    let tmp15 = tmp11;
    let items2 = [, ];
    items2[0] = tmp12;
    let tmp16 = tmp13;
    items2[1] = tmp14;
    let arr4 = items.push(items2);
    continue;
  }
  return items;
}

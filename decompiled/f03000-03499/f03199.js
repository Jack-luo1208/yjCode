function getAll(arg0) {
  let num;
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const items = [];
  const list = this[closure_1_74].list;
  for (let num = 0; num < list.length; num = num + 1) {
    let tmp2 = num;
    if (list[num][0] >= StringResult) {
      let arr1 = items.push(list[num][1]);
    }
  }
  return items;
}

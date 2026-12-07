function sampleEasingStops(arg0, arg1) {
  const items = [];
  let num = 0;
  do {
    let result = num / 256;
    let items1 = [, ];
    items1[0] = result;
    let push = items.push;
    items1[1] = arg0(result);
    let arr1 = push(items1);
    num = num + 1;
  } while (num <= 256);
  let num2 = 0.000980392156862745;
  if (typeof arg1[0] === "number") {
    let first = arg1[0];
    let first1 = arg1[0];
    const iter = arg1[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp6 = nextResult;
      if (typeof nextResult === "number") {
        let tmp13 = nextResult;
        let tmp14 = first;
        if (tmp6 < first) {
          first = nextResult;
        }
        let tmp8 = nextResult;
        let tmp9 = first1;
        if (tmp6 > first1) {
          first1 = nextResult;
        }
      }
      continue;
    }
    const diff = first1 - first;
    num2 = 0.01;
    if (diff > 0) {
      num2 = 0.25 / diff;
    }
  }
  return closure_1_7(items, Math.min(0.01, Math.max(0.0001, num2)));
}

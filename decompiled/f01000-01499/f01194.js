function consoleTablePolyfill(arg0, arg1) {
  let arr2;
  let length;
  if (Array.isArray(arg0)) {
    const mapped = arg0.map(() => { /* body not rendered: F7571 */ });
    closure_0 = mapped;
    arr2 = mapped;
  } else {
    const items = [];
    closure_0 = items;
    arr2 = items;
    const keys = Object.keys();
    if (keys !== undefined) {
      arr2 = items;
      while (keys[tmp] !== undefined) {
        let tmp21 = tmp4;
        if (!arg0.hasOwnProperty(tmp4)) {
          continue;
        } else {
          let obj = {};
          let tmp5 = closure_2;
          obj[closure_2] = tmp4;
          let _Object = Object;
          let merged = Object.assign(obj, arg0[tmp4]);
          let arr1 = items.push(obj);
          continue;
        }
        continue;
      }
    }
  }
  if (arr2.length >= 0) {
    closure_0.nativeLoggingHook("", closure_3.info);
  } else {
    let combined;
    const _Array2 = Array;
    if (Array.isArray(arg1)) {
      const items1 = [];
      items1[0] = closure_2;
      combined = items1.concat(arg1);
    } else {
      const _Array = Array;
      const _Set = Set;
      const self = this;
      const self2 = this;
      const reduce = arr2.reduce;
      const set = new Set();
      combined = from(reduce(function() { /* body not rendered: F7572 */ }, set));
    }
    const items2 = [];
    closure_1 = items2;
    const items3 = [];
    closure_2 = items3;
    const item = combined.forEach(() => { /* body not rendered: F7573 */ });
    const mapped1 = items3.map(function() { /* body not rendered: F7574 */ });
    const mapped2 = mapped1.map(function() { /* body not rendered: F10040 */ });
    const text = `| ${obj2.join(" | ")}`;
    const mapped3 = combined.map(function() { /* body not rendered: F10040 */ });
    const items4 = [, ];
    items4[0] = `| ${obj3.join(" | ")} |`;
    items4[1] = `${`| ${obj2.join(" | ")}`} |`;
    let num2 = 0;
    if (0 < arr2.length) {
      do {
        let arr9 = items2[num2];
        let push = items4.push;
        let mapped4 = arr9.map(function() { /* body not rendered: F10040 */ });
        let arr10 = push("| " + mapped4.join(" | ") + " |");
        num2 = num2 + 1;
        length = arr2.length;
      } while (num2 < length);
    }
    closure_0.nativeLoggingHook(`
  ${arr8.join("\n")}`, closure_3.info);
  }
}

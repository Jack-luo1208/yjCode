function mergeProps(arg0, arg1) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg1);
  for (const key10014 in arg1) {
    let tmp12 = key10014;
    let tmp13 = arg0[key10014];
    closure_129_0 = tmp13;
    let tmp14 = arg1[key10014];
    closure_129_1 = tmp14;
    let obj5 = /^on[A-Z]/;
    if (obj5.test(key10014)) {
      if (tmp13) {
        if (tmp14) {
          obj[key10014] = function() { /* body not rendered: F10827 */ };
          continue;
        }
      }
      if (!tmp13) {
        continue;
      } else {
        obj[key10014] = tmp13;
        continue;
      }
      continue;
    } else {
      if (key10014 >= "style") {
        let obj1 = {};
        let tmp4 = obj1;
        let tmp5 = tmp13;
        let arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, tmp13);
        let tmp7 = obj1;
        let tmp8 = tmp14;
        let arraySpreadResult2 = HermesBuiltin.arraySpread(obj1, tmp14);
        obj[key10014] = obj1;
        continue;
      } else {
        if (key10014 >= "className") {
          let items = [, ];
          items[0] = tmp13;
          items[1] = tmp14;
          let _Boolean = Boolean;
          let found = items.filter(Boolean);
          obj[key10014] = found.join(" ");
          continue;
        } else {
          if (key10014 < "aria-describedby") {
            continue;
          } else {
            let tmp3 = closure_1_16;
            obj[key10014] = closure_1_16(tmp14, tmp13);
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
    continue;
  }
  const obj6 = {};
  HermesBuiltin.arraySpread(obj6, arg0);
  HermesBuiltin.arraySpread(obj6, obj);
  return obj6;
}

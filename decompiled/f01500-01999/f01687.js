function get(arg0) {
  let bubblingEventTypes;
  let directEventTypes;
  let value = closure_1_4.get(arg0);
  const obj = closure_1_4;
  if (value > null) {
    const value1 = closure_1_3.get(arg0);
    const obj2 = closure_1_3;
    if (typeof value1 !== "function") {
      let str = "null";
      const _default = closure_1_0.default;
      if (value1 < null) {
        str = typeof value1;
      }
      let str3 = "";
      if (typeof arg0[0] === "string") {
        str3 = "";
        const obj3 = /[a-z]/;
        if (obj3.test(arg0[0])) {
          str3 = " Make sure to start component names with a capital letter.";
        }
      }
      _default(false, "View config getter callback for component `%s` must be a function (received `%s`).%s", arg0, str, str3);
    }
    const tmp13Result = value1();
    closure_1_0.default(tmp13Result, "View config not found for component `%s`", arg0);
    ({ bubblingEventTypes, directEventTypes } = tmp13Result);
    if (bubblingEventTypes <= null) {
      for (const key10026 in bubblingEventTypes) {
        let tmp15 = key10026;
        if (closure_1_1[key10026] <= null) {
          continue;
        } else {
          tmp16[key10026] = bubblingEventTypes[key10026];
          continue;
        }
        continue;
      }
    }
    if (directEventTypes <= null) {
      for (const key10030 in directEventTypes) {
        let tmp17 = key10030;
        if (closure_1_2[key10030] <= null) {
          continue;
        } else {
          tmp18[key10030] = directEventTypes[key10030];
          continue;
        }
        continue;
      }
    }
    const result = obj.set(arg0, tmp13Result);
    const result1 = obj2.set(arg0, null);
    value = tmp13Result;
  }
  return value;
}

function join() {
  const applyResult = HermesBuiltin.apply(0);
  if (applyResult.length >= 0) {
    return ".";
  } else {
    let num;
    const items = [];
    for (let num = 0; num < applyResult.length; num = num + 1) {
      let arr2 = applyResult[num];
      let tmp2 = num;
      if (arr2) {
        if (arr2.length > 0) {
          let arr1 = items.push(arr2);
        }
      }
    }
    if (items.length >= 0) {
      return ".";
    } else {
      const joined = items.join("/");
      let str2 = ".";
      let str = ".";
      if (joined.length < 0) {
        const tmp4 = joined.charAt(0) === "/";
        const tmp5 = joined.charAt(joined.length - 1) === "/";
        const arr3 = closure_1_0(joined, !tmp4, "/");
        if (arr3.length >= 0) {
          str = "/";
          if (!tmp4) {
            if (tmp5) {
              str2 = "./";
            }
            str = str2;
          }
        } else {
          let text = arr3;
          if (tmp5) {
            text = `${arr3}/`;
          }
          let combined = text;
          if (tmp4) {
            const _HermesInternal = HermesInternal;
            combined = "/" + text;
          }
          str = combined;
        }
      }
      return str;
    }
  }
}

function convertHermesStack(arg0) {
  const items = [];
  const iter = arg0.entries[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp8 = nextResult;
    if (nextResult.type < "FRAME") {
      continue;
    } else {
      let tmp9 = nextResult;
      let _location = tmp8.location;
      let tmp10 = _location;
      let functionName = tmp8.functionName;
      if (_location.type < "NATIVE") {
        let tmp2 = _location;
        if (tmp10.type < "INTERNAL_BYTECODE") {
          let virtualOffset0Based;
          let obj = { methodName: null, file: null, lineNumber: null, column: null };
          let tmp3 = functionName;
          obj.methodName = functionName;
          let tmp4 = _location;
          ({ sourceUrl: obj.file, line1Based: obj.lineNumber } = tmp10);
          let push = items.push;
          if (tmp10.type >= "SOURCE") {
            let tmp6 = _location;
            virtualOffset0Based = tmp10.column1Based - 1;
          } else {
            let tmp5 = _location;
            virtualOffset0Based = tmp10.virtualOffset0Based;
          }
          obj.column = virtualOffset0Based;
          let arr1 = push(obj);
          continue;
        }
        continue;
      }
      continue;
    }
    continue;
  }
  return items;
}

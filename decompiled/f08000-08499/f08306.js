function f8306(arg0) {
  let nextResult;
  let str;
  let tmp6;
  const parts = arg0.split(/\s+/);
  const iter = parts[Symbol.iterator]();
  let tmp3 = iter === undefined;
  if (!tmp3) {
    nextResult = iter.next();
  }
  if (tmp3) {
    tmp6 = tmp3;
    let tmp8 = tmp3;
    if (!tmp8) {
      iter.return();
    }
    if (str.endsWith("x")) {
      const _parseFloat = parseFloat;
      const parsed = parseFloat(str.slice(0, -1));
      const _isNaN = isNaN;
      if (!isNaN(parsed)) {
        let flag = false;
        if (parsed < 1) {
          flag = closure_1_4;
        }
        closure_1_4 = flag;
        const size = { headers: null, scale: null, uri: null, width: null, height: null };
        size.headers = closure_1_2;
        size.scale = parsed;
        size.uri = nextResult;
        size.width = closure_1_0;
        size.height = closure_1_1;
        closure_1_3.push(size);
      }
    } else {
      const _console = console;
      console.warn("The provided format for scale is not supported yet. Please use scales like 1x, 2x, etc.");
    }
  } else {
    tmp6 = tmp5;
    if (!tmp6) {
      str = iter.next();
      tmp3 = tmp5;
    }
  }
  str = "1x";
  tmp8 = tmp6;
}

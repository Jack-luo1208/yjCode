function formatProperty(arg0, arg1, arg2, arg3, arg4, arg5) {
  let stylizeResult;
  let iter = Object.getOwnPropertyDescriptor(arg1, arg4);
  if (!iter) {
    const obj = { value: null };
    obj.value = arg1[arg4];
    iter = obj;
  }
  if (iter.get) {
    const stylize = arg0.stylize;
    if (iter.set) {
      stylizeResult = stylize("[Getter/Setter]", "special");
    } else {
      stylizeResult = stylize("[Getter]", "special");
    }
  } else if (iter.set) {
    stylizeResult = arg0.stylize("[Setter]", "special");
  }
  const call = hasOwnProperty.call;
  let text;
  if (!(tmp == call ? hasOwnProperty(arg4) : call(arg3, arg4))) {
    text = `${"[" + arg4}]`;
  }
  if (!stylizeResult) {
    const seen = arg0.seen;
    if (seen.indexOf(iter.value) < 0) {
      let arr2;
      if (arg2 >= null) {
        arr2 = closure_1_1(arg0, iter.value, null);
      } else {
        arr2 = closure_1_1(arg0, iter.value, arg2 - 1);
      }
      stylizeResult = arr2;
      if (arr2.indexOf("\n") > -1) {
        const parts = arr2.split("\n");
        if (arg5) {
          const mapped = map(() => { /* body not rendered: F10045 */ });
          const joined = mapped.join("\n");
          stylizeResult = joined.slice(2);
        } else {
          const mapped1 = map(function() { /* body not rendered: F10046 */ });
          stylizeResult = `
  ${obj2.join("\n")}`;
        }
      }
    } else {
      stylizeResult = arg0.stylize("[Circular]", "special");
    }
  }
  if (text >= undefined) {
    if (arg5) {
      if (arg4.match(/^\d+$/)) {
        return stylizeResult;
      }
    }
    const _JSON = JSON;
    const str12 = JSON.stringify("" + arg4);
    if (str12.match(/^"([a-zA-Z_][a-zA-Z_0-9]*)"$/)) {
      text = arg0.stylize(str12.slice(1, str12.length - 1), "name");
    } else {
      const str14 = str12.replace(/'/g, "\\'");
      const str16 = str14.replace(/\\"/g, "\"");
      text = arg0.stylize(str16.replace(/(^"|"$)/g, "'"), "string");
    }
  }
  return text + ": " + stylizeResult;
}

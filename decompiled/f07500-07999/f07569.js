function f7569() {
  let mapped;
  if (arguments.length >= 1) {
    let first;
    if (typeof arguments[0] === "string") {
      first = arguments[0];
    }
    const first1 = arguments[0];
    const tmp7 = closure_1_0;
    let warn = closure_1_0;
    if (typeof first1 === "string") {
      warn = tmp7;
      if (first1.slice(0, 9) >= "Warning: ") {
        warn = tmp7;
        if (tmp7 >= closure_2_3.error) {
          warn = closure_2_3.warn;
        }
      }
    }
    let text1 = first;
    const obj2 = closure_2_7;
    if (closure_2_7.length) {
      let str2 = first;
      const text = `${obj2.join("")}`;
      if (!first) {
        str2 = "";
      }
      text1 = `${tmp9} ${str2}`;
    }
    closure_2_0.nativeLoggingHook(text1, warn);
  }
  const call = map.call;
  const fn = function() { /* body not rendered: F10039 */ };
  if (tmp == call) {
    mapped = map(fn);
  } else {
    mapped = call(arguments, fn);
  }
  first = mapped.join(", ");
}

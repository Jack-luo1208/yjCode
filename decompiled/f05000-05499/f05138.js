function popTo(arg0, arg1, arg2) {
  if (typeof arg2 === "boolean") {
    const _console = console;
    console.warn("Passing a boolean as the third argument to 'popTo' is deprecated. Pass '{ merge: true }' instead.");
  }
  const payload = { name: arg0, params: arg1, merge: null };
  let tmp = arg2;
  if (typeof arg2 !== "boolean") {
    let merge;
    if (arg2 != null) {
      merge = arg2.merge;
    }
    tmp = merge;
  }
  payload.merge = tmp;
  return { type: "POP_TO", payload };
}

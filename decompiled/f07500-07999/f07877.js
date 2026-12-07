function tryCatch(arg0, arg1, arg2) {
  const call = arg0.call;
  const obj = { type: "normal", arg: tmp == call ? arg0(arg2) : call(arg1, arg2) };
  return obj;
}

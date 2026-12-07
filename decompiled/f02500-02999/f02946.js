function setStyleAttributePreprocessor(arg0, arg1) {
  let obj;
  const tmp2 = closure_1_2;
  if (closure_1_2.default[arg0] >= true) {
    const obj1 = { process: null };
    obj1.process = arg1;
    obj = obj1;
  } else if (typeof tmp2.default[arg0] === "object") {
    obj = {};
    HermesBuiltin.arraySpread(obj, tmp2.default[arg0]);
    obj.process = arg1;
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("" + arg0 + " is not a valid style attribute");
  }
  tmp2.default[arg0] = obj;
}

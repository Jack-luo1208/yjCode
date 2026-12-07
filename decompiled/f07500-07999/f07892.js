function f7892(arg0) {
  let constructor = typeof arg0 === "function";
  if (typeof arg0 === "function") {
    constructor = arg0.constructor;
  }
  let flag = false;
  if (constructor) {
    let tmp2 = constructor === closure_1_13;
    if (!tmp2) {
      tmp2 = (constructor.displayName || constructor.name) === "GeneratorFunction";
      const tmp3 = constructor.displayName || constructor.name;
    }
    flag = tmp2;
  }
  return flag;
}

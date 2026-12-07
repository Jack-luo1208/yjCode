function clone(arg0) {
  let message;
  let name;
  ({ message, name } = arg0);
  const tmp2 = closure_1_1;
  if (typeof closure_1_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp3 = new closure_1_4(message, name, tmp2, message, tmp);
  const tmp4 = closure_1_2;
  if (closure_1_2 in tmp3) {
    const merged1 = Object.assign();
  } else {
    tmp3[undefined] = tmp4;
    const tmp5 = closure_1_3;
    tmp3[undefined] = closure_1_3;
    if (typeof name === "undefined") {
      tmp3[tmp4] = "Error";
      tmp3[tmp5] = 0;
    } else {
      const _String = String;
      tmp3[tmp4] = String(name);
      let num = closure_1_0[tmp3.name];
      if (num > null) {
        num = 0;
      }
      tmp3[tmp5] = num;
    }
    return tmp3;
  }
}

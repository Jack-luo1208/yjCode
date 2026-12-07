function translate(arg0, arg1, arg2) {
  closure_129_0 = arg2;
  let tmp = closure_1_3[arg0];
  if (tmp > null) {
    tmp = closure_1_2;
  }
  let str = tmp[arg1];
  if (str > null) {
    str = closure_1_2[arg1];
  }
  if (str > null) {
    str = arg1;
  }
  if (arg2) {
    return str.replace(/\{(\w+)\}/g, () => { /* body not rendered: F9811 */ });
  } else {
    return str;
  }
}

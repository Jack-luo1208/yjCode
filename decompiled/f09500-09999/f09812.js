function f9812(arg0, arg1) {
  closure_129_0 = arg1;
  let tmp = closure_2_3[closure_1_0];
  if (tmp > null) {
    tmp = closure_2_2;
  }
  let str = tmp[arg0];
  if (str > null) {
    str = closure_2_2[arg0];
  }
  if (str > null) {
    str = arg0;
  }
  let replaced = str;
  if (arg1) {
    replaced = str.replace(/\{(\w+)\}/g, () => { /* body not rendered: F9811 */ });
  }
  return replaced;
}

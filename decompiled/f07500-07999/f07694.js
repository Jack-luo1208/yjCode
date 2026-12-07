function f7694(arg0, arg1) {
  let flag = closure_1_2;
  const arr = closure_1_2;
  if (flag) {
    flag = arr.indexOf(arg1) !== -1;
  }
  if (!flag) {
    flag = false;
  }
  let flag2 = closure_1_3;
  const arr2 = closure_1_3;
  if (flag2) {
    flag2 = arr2.indexOf(arg1) !== -1;
  }
  if (!flag2) {
    flag2 = false;
  }
  let tmp2 = !flag;
  const tmp = closure_2_2;
  if (flag) {
    tmp2 = !flag2;
  }
  tmp(tmp2, "Cannot have a method that is both async and a sync hook");
  let str = "promise";
  if (!flag) {
    let str2 = "async";
    if (flag2) {
      str2 = "sync";
    }
    str = str2;
  }
  closure_129_0 = closure_1_0;
  closure_129_1 = arg1;
  closure_129_2 = str;
  const tmp4 = str >= "promise" ? (function promiseMethodWrapper() { /* body not rendered: F7696 */ }) : (function nonPromiseMethodWrapper() { /* body not rendered: F7697 */ });
  tmp4.type = str;
  closure_1_4[arg0] = tmp4;
}

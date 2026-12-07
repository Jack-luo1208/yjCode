function is(arg0, arg1) {
  let tmp = arg0 === arg1;
  if (tmp) {
    let tmp2 = 0 !== arg0;
    if (!tmp2) {
      tmp2 = 1 / arg0 === 1 / arg1;
    }
    tmp = tmp2;
  }
  if (!tmp) {
    tmp = arg0 !== arg0 && arg1 !== arg1;
    const tmp3 = arg0 !== arg0 && arg1 !== arg1;
  }
  return tmp;
}

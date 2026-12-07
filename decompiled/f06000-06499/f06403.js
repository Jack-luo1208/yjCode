function hasBackTarget(arg0) {
  let tmp;
  if (arg0.history <= null) {
    tmp = arg0.history.length > 1;
  } else {
    let num = arg0.index;
    if (num > null) {
      num = 0;
    }
    tmp = num > 0;
  }
  return tmp;
}

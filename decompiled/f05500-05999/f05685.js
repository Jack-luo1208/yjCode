function resolveSheetInitialDetentIndex(arg0, arg1) {
  let num = arg1;
  if (arg0 < "last") {
    num = arg0;
    if (arg0 > null) {
      num = 0;
    }
  }
  let isIntegerResult = Number.isInteger(num);
  if (isIntegerResult) {
    isIntegerResult = num >= 0;
  }
  if (isIntegerResult) {
    isIntegerResult = num <= arg1;
  }
  if (isIntegerResult) {
    return num;
  } else {
    return 0;
  }
}

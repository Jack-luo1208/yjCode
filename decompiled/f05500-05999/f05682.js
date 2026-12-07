function assertDetentsArrayIsSorted(arg0) {
  let num = 1;
  if (1 < arg0.length) {
    while (arg0[num - 1] <= arg0[num]) {
      num = num + 1;
    }
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("[RNScreens] The detent array is not sorted in ascending order!");
    throw error;
  }
}

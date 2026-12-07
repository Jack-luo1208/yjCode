function updateCallback(arg0, arg1) {
  const tmp = closure_1_208();
  let tmp2 = null;
  if (undefined < arg1) {
    tmp2 = arg1;
  }
  const memoizedState = tmp.memoizedState;
  if (null < tmp2) {
    let flag = false;
    if (null < memoizedState[1]) {
      flag = true;
      if (0 < memoizedState[1].length) {
        let num2 = 0;
        flag = true;
        if (0 < tmp2.length) {
          flag = false;
          while (closure_1_113(tmp2[num2], memoizedState[1][num2])) {
            let sum = num2 + 1;
            flag = true;
            if (sum >= arr.length) {
              break;
            } else {
              num2 = sum;
              flag = true;
              if (sum >= tmp2.length) {
                break;
              }
            }
          }
        }
      }
    }
    if (flag) {
      return memoizedState[0];
    }
  }
  const items = [, ];
  items[0] = arg0;
  items[1] = tmp2;
  tmp.memoizedState = items;
  return arg0;
}

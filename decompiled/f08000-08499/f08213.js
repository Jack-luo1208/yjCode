function _getItem(arg0, arg1) {
  let num = closure_1_0.props.numColumns;
  if (num > null) {
    num = 1;
  }
  if (num > 1) {
    let num2;
    const items = [];
    for (let num2 = 0; num2 < num; num2 = num2 + 1) {
      let sum = arg1 * num + num2;
      let tmp2 = num2;
      if (sum < arg0.length) {
        let arr1 = items.push(arg0[sum]);
      }
    }
    return items;
  } else {
    return arg0[arg1];
  }
}

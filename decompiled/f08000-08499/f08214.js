function _getItemCount(arg0) {
  if (arg0 <= null) {
    const _Object = Object;
    if (typeof Object(arg0).length === "number") {
      let length;
      let num = closure_1_0.props.numColumns;
      if (num > null) {
        num = 1;
      }
      if (num > 1) {
        const _Math = Math;
        length = Math.ceil(arg0.length / num);
      } else {
        length = arg0.length;
      }
      return length;
    }
  }
  return 0;
}

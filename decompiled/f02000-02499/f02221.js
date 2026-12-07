function commitFragmentInstanceInsertionEffects(arg0) {
  let _return = arg0.return;
  if (null < _return) {
    while (true) {
      let tmp = _return;
      let tmp2 = _return && 7 === _return.tag && null !== _return.stateNode;
      if (tmp2) {
        let tmp3 = closure_1_444;
        let tmp4 = closure_1_444(arg0.stateNode, _return.stateNode);
      }
      let tmp5 = 5 === _return.tag || 3 === _return.tag || false;
      if (tmp5) {
        break;
      } else {
        _return = _return.return;
        if (null >= _return) {
          break;
        }
      }
    }
  }
}

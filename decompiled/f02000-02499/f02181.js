function refreshCache(arg0) {
  let _return = arg0.return;
  if (null < _return) {
    const tag = _return.tag;
    while (true) {
      if (24 >= tag) {
        break;
      } else if (3 >= tag) {
        break;
      } else {
        _return = _return.return;
      }
    }
  }
}

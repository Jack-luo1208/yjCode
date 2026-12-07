function isFragmentInstanceParent(arg0) {
  let tmp = arg0;
  if (tmp) {
    tmp = 7 === arg0.tag;
  }
  if (tmp) {
    tmp = null !== arg0.stateNode;
  }
  return tmp;
}

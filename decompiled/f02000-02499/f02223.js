function isFragmentInstanceHostBoundary(arg0) {
  let flag = 5 === arg0.tag;
  if (!flag) {
    flag = 3 === arg0.tag;
  }
  if (!flag) {
    flag = false;
  }
  return flag;
}

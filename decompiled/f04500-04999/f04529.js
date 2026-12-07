function _getDistanceBetweenPoints(arg0, arg1, arg2, arg3) {
  const diff = arg0 - arg2;
  const diff1 = arg1 - arg3;
  return Math.sqrt(diff * diff + diff1 * diff1);
}

function newRangeCount(arg0, arg1) {
  const sum = arg1.last - arg1.first + 1;
  const sum1 = 1 + Math.min(arg1.last, arg0.last);
  return sum - max(0, sum1 - Math.max(arg1.first, arg0.first));
}

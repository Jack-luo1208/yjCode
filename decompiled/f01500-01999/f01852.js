function pointsDiffer(arg0, arg1) {
  const point = arg0 || closure_1_0;
  const point2 = arg1 || closure_1_0;
  let tmp = point !== point2;
  if (tmp) {
    tmp = point.x !== point2.x || point.y !== point2.y;
    const tmp2 = point.x !== point2.x || point.y !== point2.y;
  }
  return tmp;
}

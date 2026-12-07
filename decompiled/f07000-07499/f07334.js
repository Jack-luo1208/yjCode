function canPreview(arg0) {
  let obj = arg0;
  const canPreview = super_.canPreview;
  if (arg0 > null) {
    obj = {};
  }
  return canPreview(obj);
}

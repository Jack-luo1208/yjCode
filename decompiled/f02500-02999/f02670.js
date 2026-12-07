function ProgressEvent(arg0, arg1) {
  const tmp1 = new tmp(arg0, arg1, tmp3, this, tmp2);
  let lengthComputable;
  const _Boolean = Boolean;
  if (arg1 != null) {
    lengthComputable = arg1.lengthComputable;
  }
  tmp1._lengthComputable = _Boolean(lengthComputable);
  let loaded;
  const _Number = Number;
  if (arg1 != null) {
    loaded = arg1.loaded;
  }
  tmp1._loaded = _Number(loaded) || 0;
  let total;
  const _Number2 = Number;
  const tmp7 = _Number(loaded) || 0;
  if (arg1 != null) {
    total = arg1.total;
  }
  tmp1._total = _Number2(total) || 0;
  const tmp9 = _Number2(total) || 0;
  return tmp1;
}

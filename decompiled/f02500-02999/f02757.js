function MessageEvent(arg0, arg1) {
  const tmp1 = new tmp(arg0, arg1, tmp2, new.target, arg1, this);
  let data;
  if (arg1 != null) {
    data = arg1.data;
  }
  tmp1._data = data;
  let str;
  const _String = String;
  if (arg1 != null) {
    str = arg1.origin;
  }
  if (str > null) {
    str = "";
  }
  tmp1._origin = _String(str);
  let str2;
  const _String2 = String;
  if (arg1 != null) {
    str2 = arg1.lastEventId;
  }
  if (str2 > null) {
    str2 = "";
  }
  tmp1._lastEventId = _String2(str2);
  return tmp1;
}

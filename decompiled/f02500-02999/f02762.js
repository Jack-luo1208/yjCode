function CloseEvent(arg0, arg1) {
  const tmp1 = new tmp(arg0, arg1, tmp3, this, tmp2, new.target);
  let wasClean;
  const _Boolean = Boolean;
  if (arg1 != null) {
    wasClean = arg1.wasClean;
  }
  tmp1._wasClean = _Boolean(wasClean);
  let code;
  const _Number = Number;
  if (arg1 != null) {
    code = arg1.code;
  }
  tmp1._code = _Number(code) || 0;
  let reason;
  const tmp7 = _Number(code) || 0;
  if (arg1 != null) {
    reason = arg1.reason;
  }
  let str = "";
  if (reason != null) {
    const _String = String;
    str = String(arg1.reason);
  }
  tmp1._reason = str;
  return tmp1;
}

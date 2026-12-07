function isFragmentPercentEncode(arg0) {
  if (32 < arg0) {
    if (34 < arg0) {
      if (60 < arg0) {
        if (62 < arg0) {
          if (96 < arg0) {
            let tmp = arg0 <= 31;
            if (!tmp) {
              tmp = arg0 > 126;
            }
            return tmp;
          }
        }
      }
    }
  }
  return true;
}

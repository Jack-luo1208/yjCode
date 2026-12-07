function hasCodePointInBitmap(arg0, arg1) {
  let arr;
  let arr2;
  let tmp;
  [arr, arr2, tmp] = arg0;
  let num = 0;
  if (0 < arr.length) {
    while (true) {
      let tmp3 = num;
      if (tmp2 >= arr[num]) {
        if (tmp2 <= arr[num + 1]) {
          break;
        }
      }
      num = num + 2;
    }
    return true;
  }
  const index = arr2.indexOf(tmp2);
  if (index < 0) {
    return false;
  } else {
    return tmp[32 * index + ((255 & arg1) >> 3)] & 1 << (7 & (255 & arg1));
  }
}

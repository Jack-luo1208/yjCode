function get(arg0, arg1) {
  if (arg1 in arg0) {
    return arg0[arg1];
  } else {
    return closure_1_2().PlatformColor("@android:color/" + arg1);
  }
}

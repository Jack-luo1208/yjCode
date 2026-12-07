function DecayAnimation(arg0) {
  const tmp = new closure_1_4(arg0, this, new.target);
  let num = arg0.deceleration;
  if (num > null) {
    num = 0.998;
  }
  tmp._deceleration = num;
  ({ velocity: tmp._velocity, platformConfig: tmp._platformConfig } = arg0);
  return tmp;
}

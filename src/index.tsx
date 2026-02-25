import HealthConnectPro from './NativeHealthConnectPro';

export function multiply(a: number, b: number): number {
  return HealthConnectPro.multiply(a, b);
}

export async function getAvailability(): Promise<string> {
  return HealthConnectPro.getAvailability();
}

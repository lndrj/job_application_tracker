export type JobApplication = {
  id: number;
  company: string;
  position: string;
  status: JobStatus;
  createdAt: string;
};
export type JobStatus = "APPLIED" | "INTERVIEW" | "OFFER" | "REJECTED";

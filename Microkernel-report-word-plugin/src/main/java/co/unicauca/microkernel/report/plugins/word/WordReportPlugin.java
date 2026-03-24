package co.unicauca.microkernel.report.plugins.word;

import co.unicauca.microkernel.report.common.entities.Appointment;
import co.unicauca.microkernel.report.common.interfaces.IReportPlugin;

public class WordReportPlugin implements IReportPlugin {

    @Override
    public String generateReport(Appointment appointment) {

        return "********** REPORTE WORD **********\n"
                + "Paciente: " + appointment.getPaciente() + "\n"
                + "Doctor: " + appointment.getDoctor() + "\n"
                + "Fecha: " + appointment.getFecha() + "\n"
                + "********************************";
    }
}